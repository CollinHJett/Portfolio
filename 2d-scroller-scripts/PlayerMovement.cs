using UnityEngine;

namespace Scenes.scripts
{
    public class PlayerMovement : MonoBehaviour
    {
        public float moveSpeed = 5f;
        public float jumpForce = 10f;
        private Rigidbody2D _rb;
        private Animator _animator;
        private bool _isGrounded;
        private bool _active = true;  // Turned off when the player dies

        public Transform groundCheck;  // Transform object placed at the player's feet in the Unity Editor
        public float groundCheckRadius = 0.2f;  // Radius of the ground detection circle
        public LayerMask groundLayer;  // Set the Ground layer in the Unity Editor

        // The ground check still touches the ground for a few frames after jumping,
        // so give the player this long (in seconds) to get off the ground before looking for a landing
        private const float JumpGraceTime = 0.1f;
        private float _lastJumpTime;

        void Start()
        {
            _rb = GetComponent<Rigidbody2D>();
            _animator = GetComponent<Animator>();
        }

        void Update()
        {
            // No more controls once the player has died
            if (!_active)
            {
                return;
            }

            GroundCheck();
            Movement();
            Jump();
        }

        void GroundCheck()
        {
            // Check if the player is grounded by performing an OverlapCircle check
            _isGrounded = Physics2D.OverlapCircle(groundCheck.position, groundCheckRadius, groundLayer);
            _animator.SetBool("isGrounded", _isGrounded);

            // Back on the ground, so the jump is over
            if (_isGrounded && Time.time > _lastJumpTime + JumpGraceTime)
            {
                _animator.SetBool("isJumping", false);
            }
        }

        void Movement()
        {
            float move = Input.GetAxis("Horizontal");
            _rb.velocity = new Vector2(move * moveSpeed, _rb.velocity.y);
            _animator.SetBool("isRunning", Mathf.Abs(move) > 0);
        }

        void Jump()
        {
            if (Input.GetButtonDown("Jump") && _isGrounded)
            {
                _rb.AddForce(new Vector2(0f, jumpForce), ForceMode2D.Impulse);
                _animator.SetBool("isJumping", true);
                _lastJumpTime = Time.time;
            }
        }

        // Called by Player when the player dies: turns the controls off and does a small hop before falling
        public void StopControls()
        {
            _active = false;
            MiniJump();
        }

        private void MiniJump()
        {
            _rb.velocity = new Vector2(_rb.velocity.x, jumpForce / 2);
        }

        // Visualize the ground check in the editor
        private void OnDrawGizmos()
        {
            // Nothing to draw until the ground check has been set in the editor
            if (groundCheck == null)
            {
                return;
            }

            Gizmos.color = Color.red;
            Gizmos.DrawWireSphere(groundCheck.position, groundCheckRadius);
        }
    }
}

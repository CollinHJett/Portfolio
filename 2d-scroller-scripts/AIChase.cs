using UnityEngine;

namespace Scenes.scripts
{
    public class AIChase : MonoBehaviour
    {

        public float chaseSpeed;
        public GameObject target;
        private bool _isGrounded;

        private Animator _animator;

        public LayerMask groundLayer;
        public Transform groundCheck;
        public float groundCheckRadius = 0.2f;


        void Start()
        {
            _animator = GetComponent<Animator>();
        }

        void enemyGroundCheck()
        {
            // check
            _isGrounded = Physics2D.OverlapCircle(groundCheck.position, groundCheckRadius, groundLayer);

            // update the animator
            _animator.SetBool("isGrounded", _isGrounded);

            // if grounded, reset
            if (_isGrounded)
            {
                _animator.SetBool("isJumping", false);
            }
        }

        // Call this update once per frame to check for ground
        void Update()
        {
            enemyGroundCheck();
            transform.position =
                Vector2.MoveTowards(transform.position, target.transform.position, chaseSpeed * Time.deltaTime);
        }
    }
}
